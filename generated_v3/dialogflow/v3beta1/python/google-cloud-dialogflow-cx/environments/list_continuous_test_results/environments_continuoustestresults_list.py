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

# [START dialogflow_v3beta1_environments_continuoustestresults_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def list_continuous_test_results(
    project_id: str, location_id: str, agent_id: str, environment_id: str
) -> None:
    """List continuous test results for a Dialogflow CX environment.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1')
        agent_id: ID of the Agent (for example, 'example-agent-id')
        environment_id: ID of the Environment (for example,
          'example-environment-id')
    """
    client_options = None
    if location_id and location_id != "global":
        client_options = {
            "api_endpoint": f"{location_id}-dialogflow.googleapis.com"
        }

    client = dialogflowcx_v3beta1.EnvironmentsClient(
        client_options=client_options
    )

    parent = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
        f"/environments/{environment_id}"
    )

    request = dialogflowcx_v3beta1.ListContinuousTestResultsRequest(
        parent=parent,
    )

    try:
        response = client.list_continuous_test_results(request=request)
        count = 0
        for result in response:
            count += 1
            print(f"Continuous test result name: {result.name}")
            print(f"Result status: {result.result}")
        if count == 0:
            print(f"No continuous test results found for environment: {environment_id}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list continuous test results for project={project_id} "
            f"location={location_id} agent={agent_id} environment={environment_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END dialogflow_v3beta1_environments_continuoustestresults_list]