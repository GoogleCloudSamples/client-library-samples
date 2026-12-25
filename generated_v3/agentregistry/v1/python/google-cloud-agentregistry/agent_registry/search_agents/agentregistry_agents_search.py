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

# [START agentregistry_v1_agentregistry_agents_search]
import sys

import google.api_core.exceptions
from google.cloud import agentregistry_v1


def search_agents(project_id: str, location_id: str) -> None:
    """Searches for agents within a specified location.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud location where the resources reside (for
          example, 'global').
    """
    client = agentregistry_v1.AgentRegistryClient()

    parent = f"projects/{project_id}/locations/{location_id}"

    request = agentregistry_v1.SearchAgentsRequest(
        parent=parent,
    )

    try:
        response = client.search_agents(request=request)
        for agent in response:
            print(f"Agent name: {agent.name}")
            print(f"Display name: {agent.display_name}")
        print("Search completed successfully.")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to search agents for project_id={project_id} "
            f"location_id={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END agentregistry_v1_agentregistry_agents_search]