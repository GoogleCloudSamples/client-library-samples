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

# [START ces_v1_agentservice_guardrail_delete]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1

client = ces_v1.AgentServiceClient()


def delete_guardrail(
    project_id: str, location_id: str, app_id: str, guardrail_id: str
) -> None:
    """Deletes a guardrail in an Agentic application.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location where the CES app is deployed.
        app_id: The identifier of the parent CES app.
        guardrail_id: The identifier of the guardrail to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/apps/{app_id}/guardrails/{guardrail_id}"

    request = ces_v1.DeleteGuardrailRequest(
        name=name,
    )

    try:
        client.delete_guardrail(request=request)
        print(f"Deleted guardrail: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete guardrail project_id={project_id} location_id={location_id} app_id={app_id} guardrail_id={guardrail_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_agentservice_guardrail_delete]