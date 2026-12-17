variable "location" {
  default = "centralus"
}

variable "resource_group_name" {
  default = "proj_bank"
}

variable "network_security_group" {
  default = "proj-nsg"
}

variable "virtual_network" {
  default = "proj-vn"
}

variable "subnet" {
  default = "proj-public-subnet"
}

variable "vm_name" {
  default = "agent-1"
}

variable "vm_size" {
  default = "Standard_D2alds_v7"
}

variable "admin_username" {
  default = "azureuser"
}

variable "ssh_public_key" {
  type        = string
  description = "Your SSH public key"
}

variable "ssh_allowed_ip" {
  type        = string
  description = "Public IP allowed to connect using SSH"
}

