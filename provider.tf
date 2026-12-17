
terraform {
  required_providers {
    azurerm = {
      source  = "hashicorp/azurerm"
      version = "= 5.16.0"
    }
  }
}

provider "azurerm" {
  features {}

  subscription_id = "84dde005-dc5d-4e5d-969e-783ecbcfccec"
}
    