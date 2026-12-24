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

# [START ces_v1_agentservice_guardrails_list]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1

client = ces_v1.AgentServiceClient()


def list_guardrails(project_id: str, location_id: str, app_id: str) -> None:
    """List guardrails in a CES app.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location where the app is hosted.
        app_id: The ID of the CES app whose guardrails are to be listed.
    """
    # Construct the parent resource path identifying the app.
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"

    request = ces_v1.ListGuardrailsRequest(parent=parent)

    try:
        response = client.list_guardrails(request=request)
        for guardrail in response:
            print(f"Create Time: {guardrail.create_time}")
            print(f"Display Name: {guardrail.display_name}")
            print(f"Enabled: {guardrail.enabled}")
            print(f"Guardrail Name: {guardrail.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: list_guardrails failed for project_id={project_id} "
            f"location_id={location_id} app_id={app_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_agentservice_guardrails_list]