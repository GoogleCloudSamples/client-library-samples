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

# [START dialogflow_v3beta1_securitysettingsservice_securitysettings_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def get_security_settings(
    project_id: str, location_id: str, security_settings_id: str
) -> None:
    """Retrieves the specified security settings.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global' or 'us-central1').
        security_settings_id: The server-generated ID of the security settings.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3beta1.SecuritySettingsServiceClient(
        client_options=client_options
    )

    name = f"projects/{project_id}/locations/{location_id}/securitySettings/{security_settings_id}"

    request = dialogflowcx_v3beta1.GetSecuritySettingsRequest(
        name=name,
    )

    try:
        response = client.get_security_settings(request=request)
        print(f"Retrieved security settings: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetSecuritySettings request failed for security settings {security_settings_id} "
            f"in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_securitysettingsservice_securitysettings_get]