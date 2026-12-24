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

# [START dialogflow_v3_versions_compare_versions]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def compare_versions(
    project_id: str,
    location_id: str,
    agent_id: str,
    flow_id: str,
    base_version_id: str,
    target_version_id: str,
) -> None:
    """Compares two versions of a Dialogflow CX flow.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX Agent (for example, 'example-agent-id').
        flow_id: The server-generated ID of the Flow (for example, '00000000-0000-0000-0000-000000000000').
        base_version_id: The server-generated ID of the base version, or '0' for the draft version.
        target_version_id: The server-generated ID of the target version, or '0' for the draft version.
    """
    target_version = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"flows/{flow_id}/versions/{target_version_id}"
    )
    base_version = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"flows/{flow_id}/versions/{base_version_id}"
    )

    client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    regional_client = dialogflowcx_v3.VersionsClient(client_options=client_options)

    request = dialogflowcx_v3.CompareVersionsRequest(
        base_version=base_version,
        target_version=target_version,
    )

    try:
        response = regional_client.compare_versions(request=request)
        print(f"Comparison completed at: {response.compare_time}")
        print(f"Base version JSON length: {len(response.base_version_content_json)}")
        print(
            f"Target version JSON length: {len(response.target_version_content_json)}"
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to compare versions for project_id={project_id}, "
            f"location_id={location_id}, agent_id={agent_id}, flow_id={flow_id}, "
            f"base_version_id={base_version_id}, target_version_id={target_version_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_versions_compare_versions]