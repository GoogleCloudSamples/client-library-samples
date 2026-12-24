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

# [START geminidataanalytics_v1beta_dataagentservice_dataagent_delete]
import sys

import google.api_core.exceptions
from google.cloud import geminidataanalytics_v1beta

client = geminidataanalytics_v1beta.DataAgentServiceClient()


def delete_data_agent(project_id: str, location_id: str, data_agent_id: str) -> None:
    """Deletes a DataAgent in a given project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the DataAgent.
        data_agent_id: The identifier of the DataAgent to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/dataAgents/{data_agent_id}"

    try:
        # DeleteDataAgent initiates a long-running operation
        operation = client.delete_data_agent(name=name)
        operation.result()
        print(f"Deleted DataAgent: {name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: delete_data_agent failed for project_id={project_id} "
            f"location_id={location_id} data_agent_id={data_agent_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END geminidataanalytics_v1beta_dataagentservice_dataagent_delete]