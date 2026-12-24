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

# [START dialogflow_v3_environments_continuoustestresults_list]
import sys

from google.api_core import exceptions
from google.cloud import dialogflowcx_v3


def list_continuous_test_results(
    project_id: str, location_id: str, agent_id: str, environment_id: str
) -> None:
    """Lists continuous test results for a Dialogflow CX environment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located.
        agent_id: The server-generated ID of the Dialogflow CX agent.
        environment_id: The ID of the environment.
    """
    if location_id != "global":
        api_endpoint = f"{location_id}-dialogflow.googleapis.com"
        client = dialogflowcx_v3.EnvironmentsClient(
            client_options={"api_endpoint": api_endpoint}
        )
    else:
        client = dialogflowcx_v3.EnvironmentsClient()

    parent = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"environments/{environment_id}"
    )

    try:
        request = dialogflowcx_v3.ListContinuousTestResultsRequest(
            parent=parent,
        )
        response = client.list_continuous_test_results(request=request)

        found = False
        for continuous_test_result in response:
            found = True
            print(f"Continuous test result: {continuous_test_result.name}")
            print(f"Result status: {continuous_test_result.result}")

        if not found:
            print(
                f"No continuous test results found for environment: {environment_id}"
            )
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListContinuousTestResults request failed for environment"
            f" {environment_id} in project {project_id} and location"
            f" {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_environments_continuoustestresults_list]