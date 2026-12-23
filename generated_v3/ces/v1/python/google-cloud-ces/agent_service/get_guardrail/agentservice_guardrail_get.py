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

# [START ces_v1_agentservice_guardrail_get]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1

client = ces_v1.AgentServiceClient()


def get_guardrail(
    project_id: str, location_id: str, app_id: str, guardrail_id: str
) -> None:
    """Retrieve a CES guardrail by resource name.

    Args:
        project_id: The Google Cloud project ID hosting the CES application.
        location_id: The Google Cloud location where the CES application
          is located.
        app_id: The ID of the parent CES application.
        guardrail_id: The ID of the guardrail to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/apps/{app_id}/guardrails/{guardrail_id}"

    try:
        response = client.get_guardrail(name=name)
        print(f"Create Time: {response.create_time}")
        print(f"Display Name: {response.display_name}")
        print(f"Enabled: {response.enabled}")
        print(f"Name: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get guardrail {guardrail_id} in app {app_id} "
            f"(project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_agentservice_guardrail_get]