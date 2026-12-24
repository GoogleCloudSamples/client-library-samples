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

# [START dialogflow_v3_environments_run_continuous_test]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3

client = dialogflowcx_v3.EnvironmentsClient()


def run_continuous_test(
    project_id: str, location_id: str, agent_id: str, environment_id: str
) -> None:
    """Runs continuous tests on a specified Dialogflow CX environment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located
            (for example, 'us-central1').
        agent_id: The unique identifier of the Dialogflow CX agent.
        environment_id: The unique identifier of the Dialogflow CX environment.
    """
    environment = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"environments/{environment_id}"
    )

    if location_id != "global":
        client = dialogflowcx_v3.EnvironmentsClient(
            client_options={
                "api_endpoint": f"{location_id}-dialogflow.googleapis.com"
            }
        )

    request = dialogflowcx_v3.RunContinuousTestRequest(
        environment=environment,
    )

    try:
        operation = client.run_continuous_test(request=request)
        response = operation.result()
        print(f"Continuous test result name: {response.continuous_test_result.name}")
        print(f"Test result: {response.continuous_test_result.result.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the environment exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: RunContinuousTest request failed for environment {environment_id} "
            f"in agent {agent_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_environments_run_continuous_test]