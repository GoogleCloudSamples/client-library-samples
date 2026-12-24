# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START licensemanager_v1_licensemanager_configuration_create]
import sys

import google.api_core.exceptions
from google.cloud import licensemanager_v1


def create_configuration(
    configuration_id: str, project_id: str, location_id: str, product_id: str
) -> None:
    """Creates a license configuration.

    Args:
        configuration_id: The caller-chosen identifier for the new configuration.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or region ID (for example, 'us-central1').
        product_id: The identifier of the SPLA product to associate with the configuration.
    """
    client = licensemanager_v1.LicenseManagerClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    configuration = licensemanager_v1.Configuration(
        display_name="example-configuration",
        product=f"projects/{project_id}/locations/{location_id}/products/{product_id}",
        license_type=licensemanager_v1.LicenseType.LICENSE_TYPE_PER_MONTH_PER_USER,
        current_billing_info=licensemanager_v1.BillingInfo(
            user_count_billing=licensemanager_v1.UserCountBillingInfo(
                user_count=10
            )
        ),
        next_billing_info=licensemanager_v1.BillingInfo(
            user_count_billing=licensemanager_v1.UserCountBillingInfo(
                user_count=10
            )
        ),
    )

    # Clean up any existing configuration for the product or configuration ID.
    try:
        for existing in client.list_configurations(parent=parent):
            if (
                existing.product == configuration.product
                or existing.name.endswith(f"/{configuration_id}")
            ):
                client.delete_configuration(name=existing.name).result()
    except google.api_core.exceptions.GoogleAPICallError:
        pass

    try:
        request = licensemanager_v1.CreateConfigurationRequest(
            parent=parent,
            configuration_id=configuration_id,
            configuration=configuration,
        )
        # CreateConfiguration initiates a long-running operation.
        operation = client.create_configuration(request=request)
        response = operation.result()
        print(f"Created configuration: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            "Error: Check that the configuration ID is unique and the"
            f" product is not already configured: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the product and location exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateConfiguration request failed for configuration"
            f" {configuration_id} in project {project_id} and location"
            f" {location_id}: {e}",
            file=sys.stderr,
        )
# [END licensemanager_v1_licensemanager_configuration_create]