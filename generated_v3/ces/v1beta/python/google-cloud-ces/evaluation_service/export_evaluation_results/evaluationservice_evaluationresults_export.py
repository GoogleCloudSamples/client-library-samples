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

# [START ces_v1beta_evaluationservice_export_evaluation_results]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta


def export_evaluation_results(
    project_id: str,
    location_id: str,
    app_id: str,
    evaluation_id: str,
    evaluation_result_id: str,
) -> None:
    """Exports evaluation results for a Customer Engagement Suite evaluation.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        app_id: The ID of the app (for example, 'example-app-id').
        evaluation_id: The ID of the evaluation (for example, 'example-evaluation-id').
        evaluation_result_id: The ID of the evaluation result to export (for example, 'example-evaluation-result-id').
    """
    client = ces_v1beta.EvaluationServiceClient()

    parent = (
        f"projects/{project_id}/locations/{location_id}/apps/{app_id}"
        f"/evaluations/{evaluation_id}"
    )
    names = [
        f"projects/{project_id}/locations/{location_id}/apps/{app_id}"
        f"/evaluations/{evaluation_id}/results/{evaluation_result_id}"
    ]

    request = ces_v1beta.ExportEvaluationResultsRequest(
        parent=parent,
        names=names,
    )

    try:
        operation = client.export_evaluation_results(request=request)
        response = operation.result()
        print(f"Export evaluation results completed: {response}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: export_evaluation_results failed for project_id={project_id} "
            f"location_id={location_id} app_id={app_id} "
            f"evaluation_id={evaluation_id} evaluation_result_id={evaluation_result_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_evaluationservice_export_evaluation_results]