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

# [START ces_v1beta_evaluationservice_export_evaluations]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.EvaluationServiceClient()


def export_evaluations(
    project_id: str, location_id: str, app_id: str, evaluation_id: str
) -> None:
    """Export evaluations from a CES app.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        app_id: ID of the App (for example, 'example-app-id')
        evaluation_id: ID of the Evaluation to export (for example, 'example-evaluation-id'). Read from an existing evaluation.
    """
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"
    names = [f"{parent}/evaluations/{evaluation_id}"]
    include_evaluations = True

    request = ces_v1beta.ExportEvaluationsRequest(
        parent=parent,
        names=names,
        include_evaluations=include_evaluations,
    )

    try:
        operation = client.export_evaluations(request=request)
        response = operation.result()
        print(f"Exported evaluations: {response}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: export_evaluations failed for project_id={project_id}, "
            f"location_id={location_id}, app_id={app_id}, evaluation_id={evaluation_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_evaluationservice_export_evaluations]