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

# [START discoveryengine_v1beta_licenseconfigservice_licenseconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta

client = discoveryengine_v1beta.LicenseConfigServiceClient()


def get_license_config(
    project_id: str, location_id: str, license_config_id: str
) -> None:
    """Use the get_license_config method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location of the license config, typically 'global'.
        license_config_id: The ID of the license config, such as 'search' or 'search_and_assistant'.
    """
    name = f"projects/{project_id}/locations/{location_id}/licenseConfigs/{license_config_id}"

    request = discoveryengine_v1beta.GetLicenseConfigRequest(name=name)

    try:
        response = client.get_license_config(request=request)
        print(f"Retrieved license config: {response.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: GetLicenseConfig request failed for license config {license_config_id} at location {location_id} in project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END discoveryengine_v1beta_licenseconfigservice_licenseconfig_get]