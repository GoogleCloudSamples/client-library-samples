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

# [START ces_v1beta_evaluationservice_run_evaluation]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta


def run_evaluation(project_id: str, location_id: str, app_id: str) -> None:
    """Runs an evaluation for a CES application.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the service is located (for example, 'us').
        app_id: The ID of the CES App to evaluate (for example, 'example-app-id').
    """
    client = ces_v1beta.EvaluationServiceClient(transport="rest")

    app = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"

    try:
        evaluations = [
            evaluation.name
            for evaluation in client.list_evaluations(parent=app)
        ]
        if not evaluations:
            raise ValueError(f"No evaluations found for app: {app}")

        request = ces_v1beta.RunEvaluationRequest(
            app=app,
            evaluations=evaluations,
        )
        operation = client.run_evaluation(request=request)
        # Wait for the long-running evaluation operation to complete.
        response = operation.result()
        print(f"Evaluation Run: {response.evaluation_run}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: run_evaluation failed for project_id={project_id}, "
            f"location_id={location_id}, app_id={app_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_evaluationservice_run_evaluation]