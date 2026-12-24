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

# [START certificatemanager_v1_certificatemanager_trustconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import certificate_manager_v1

client = certificate_manager_v1.CertificateManagerClient()


def get_trust_config(project_id: str, location_id: str, trust_config_id: str) -> None:
    """Retrieves a trust config resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (for example, 'global' or a regional location).
        trust_config_id: The identifier of the trust config to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/trustConfigs/{trust_config_id}"
    request = certificate_manager_v1.GetTrustConfigRequest(name=name)

    try:
        response = client.get_trust_config(request=request)
        print(f"Retrieved trust config: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetTrustConfig request failed for trust config {trust_config_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END certificatemanager_v1_certificatemanager_trustconfig_get]