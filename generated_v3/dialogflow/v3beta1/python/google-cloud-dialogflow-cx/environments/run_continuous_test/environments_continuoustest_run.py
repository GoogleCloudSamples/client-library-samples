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

# [START dialogflow_v3beta1_environments_run_continuous_test]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def run_continuous_test(
    project_id: str, location_id: str, agent_id: str, environment_id: str
) -> None:
    """Executes continuous test cases for a specified environment.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX Agent (for example, '12345678-1234-1234-1234-123456789abc').
        environment_id: The ID of the environment (for example, 'example-environment-id').
    """
    client_options = (
        {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        if location_id != "global"
        else None
    )
    client = dialogflowcx_v3beta1.EnvironmentsClient(client_options=client_options)

    environment = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
        f"/environments/{environment_id}"
    )

    request = dialogflowcx_v3beta1.RunContinuousTestRequest(
        environment=environment,
    )

    try:
        operation = client.run_continuous_test(request=request)
        print(f"Waiting for operation to complete: {operation.operation.name}")

        response = operation.result()
        result = response.continuous_test_result
        print(f"Continuous test result: {result.name}")
        print(f"Result: {result.result.name}")
        print(f"Run time: {result.run_time}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to run continuous test for project={project_id}, "
            f"location={location_id}, agent={agent_id}, environment={environment_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_environments_run_continuous_test]