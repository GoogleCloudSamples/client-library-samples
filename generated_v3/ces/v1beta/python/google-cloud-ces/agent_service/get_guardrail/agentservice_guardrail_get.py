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

# [START ces_v1beta_agentservice_guardrail_get]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.AgentServiceClient()


def get_guardrail(
    project_id: str, location_id: str, app_id: str, guardrail_id: str
) -> None:
    """Retrieves a CES guardrail by resource name.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The CES location ID (for example, 'us' or 'eu').
        app_id: The ID of the CES app containing the guardrail.
        guardrail_id: The ID of the guardrail to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/apps/{app_id}/"
        f"guardrails/{guardrail_id}"
    )

    try:
        response = client.get_guardrail(name=name)
        print(f"Resource ID: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Enabled: {response.enabled}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"error: guardrail not found (project_id={project_id}, "
            f"location_id={location_id}, app_id={app_id}, "
            f"guardrail_id={guardrail_id}): {exc.message}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: get_guardrail failed (project_id={project_id}, "
            f"location_id={location_id}, app_id={app_id}, "
            f"guardrail_id={guardrail_id}): {exc.message}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_guardrail_get]