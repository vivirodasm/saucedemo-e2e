from playwright.sync_api import sync_playwright
import os


def before_all(context):
    context.playwright = sync_playwright().start()

    context.headless = os.getenv("HEADLESS", "true").lower() == "true"

    context.browser = context.playwright.chromium.launch(
        headless=context.headless,
        args=["--start-maximized"] if not context.headless else []
    )


def before_scenario(context, scenario):
    context.page = context.browser.new_page(
        no_viewport=not context.headless
    )
    context.page.set_default_timeout(10000)


def after_scenario(context, scenario):
    if hasattr(context, "page") and scenario.status == "failed":
        os.makedirs("reports/screenshots", exist_ok=True)
        screenshot_name = scenario.name.replace(" ", "_").replace("/", "_")
        context.page.screenshot(
            path=f"reports/screenshots/{screenshot_name}.png",
            full_page=True
        )

    if hasattr(context, "page"):
        context.page.close()


def after_all(context):
    context.browser.close()
    context.playwright.stop()