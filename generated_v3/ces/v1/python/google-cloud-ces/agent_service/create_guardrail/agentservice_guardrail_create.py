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

# [START ces_v1_agentservice_guardrail_create]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1

client = ces_v1.AgentServiceClient()


def create_guardrail(
    project_id: str, location_id: str, app_id: str, guardrail_id: str
) -> None:
    """Creates a guardrail for a Customer Engagement Suite application.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global').
        app_id: The ID of the parent CES application.
        guardrail_id: The client-assigned identifier for the guardrail.
    """
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"

    guardrail = ces_v1.Guardrail(
        display_name="example-content-filter-guardrail",
        content_filter=ces_v1.Guardrail.ContentFilter(
            match_type=ces_v1.Guardrail.ContentFilter.MatchType.WORD_BOUNDARY_STRING_MATCH,
            banned_contents=["example-banned-phrase"],
        ),
    )

    try:
        response = client.create_guardrail(
            parent=parent,
            guardrail_id=guardrail_id,
            guardrail=guardrail,
        )
        print(f"Resource ID: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Enabled: {response.enabled}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create guardrail project_id={project_id} "
            f"location_id={location_id} app_id={app_id} "
            f"guardrail_id={guardrail_id}: {error.message}",
            file=sys.stderr,
        )
        raise


# [END ces_v1_agentservice_guardrail_create]