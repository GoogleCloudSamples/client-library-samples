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

# [START geminidataanalytics_v1_dataagentservice_accessibledataagents_list]
import sys

import google.api_core.exceptions
from google.cloud import geminidataanalytics_v1

client = geminidataanalytics_v1.DataAgentServiceClient()


def list_accessible_data_agents(project_id: str, location_id: str) -> None:
    """Lists accessible data agents in a specific location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = geminidataanalytics_v1.ListAccessibleDataAgentsRequest(
        parent=parent,
    )

    try:
        response = client.list_accessible_data_agents(request=request)
        for data_agent in response:
            print(f"Data agent name: {data_agent.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the location exists and the identifier is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListAccessibleDataAgents request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END geminidataanalytics_v1_dataagentservice_accessibledataagents_list]