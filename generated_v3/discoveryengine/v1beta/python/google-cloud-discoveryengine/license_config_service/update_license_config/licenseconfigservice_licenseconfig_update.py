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

# [START discoveryengine_v1beta_licenseconfigservice_licenseconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta
from google.protobuf import field_mask_pb2

client = discoveryengine_v1beta.LicenseConfigServiceClient()


def update_license_config(project_id: str, location_id: str, license_config_id: str) -> None:
    """Updates an existing license configuration.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID (for example, 'global').
        license_config_id: The license config ID.
    """
    license_config = discoveryengine_v1beta.LicenseConfig(
        name=f"projects/{project_id}/locations/{location_id}/licenseConfigs/{license_config_id}",
        auto_renew=True,
    )
    update_mask = field_mask_pb2.FieldMask(paths=["auto_renew"])

    try:
        response = client.update_license_config(
            license_config=license_config,
            update_mask=update_mask,
        )
        print(f"Updated license configuration: {response.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Verify that the resource exists and the license configuration ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: UpdateLicenseConfig failed for license config {license_config_id} in location {location_id} and project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END discoveryengine_v1beta_licenseconfigservice_licenseconfig_update]