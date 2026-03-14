
import pytest
from selenium import webdriver

@pytest.fixture
def driver():
    driver = webdriver.Chrome()
    driver.get("https://www.w3schools.com/")
    yield driver
    driver.quit()

def test_logo_present(driver):
    logo = driver.find_element("xpath","//a[@class='w3schools-logo']")
    assert logo.is_displayed()
