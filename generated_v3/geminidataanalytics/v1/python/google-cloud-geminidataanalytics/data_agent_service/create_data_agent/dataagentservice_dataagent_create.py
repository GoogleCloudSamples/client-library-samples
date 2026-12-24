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

# [START geminidataanalytics_v1_dataagentservice_dataagent_create]
import sys

import google.api_core.exceptions
from google.cloud import geminidataanalytics_v1

client = geminidataanalytics_v1.DataAgentServiceClient()


def create_data_agent(project_id: str, location_id: str, data_agent_id: str) -> None:
    """Creates a Gemini Data Analytics data agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the data agent (for
          example, 'global').
        data_agent_id: The caller-chosen ID to give the data agent. Must start
          with a lowercase letter, contain only lowercase letters, numbers, and
          hyphens, and be up to 63 characters.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    data_agent = geminidataanalytics_v1.DataAgent(
        display_name="Example Data Agent"
    )

    try:
        # CreateDataAgent initiates a long-running operation
        operation = client.create_data_agent(
            parent=parent,
            data_agent_id=data_agent_id,
            data_agent=data_agent,
        )
        response = operation.result()
        print(f"Resource ID: {response.name}")
        print(f"Display Name: {response.display_name}")
        if response.create_time:
            print(f"Creation Date: {response.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create data agent {data_agent_id} in "
            f"project={project_id}, location={location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END geminidataanalytics_v1_dataagentservice_dataagent_create]