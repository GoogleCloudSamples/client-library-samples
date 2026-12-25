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

# [START ces_v1beta_evaluationservice_evaluationexpectation_update]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta
from google.protobuf import field_mask_pb2

client = ces_v1beta.EvaluationServiceClient()


def update_evaluation_expectation(
    project_id: str,
    location_id: str,
    app_id: str,
    evaluation_expectation_id: str,
) -> None:
    """Updates an existing evaluation expectation.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
        app_id: The ID of the CES app.
        evaluation_expectation_id: The ID of the evaluation expectation to update.
    """
    evaluation_expectation_name = (
        f"projects/{project_id}/locations/{location_id}/apps/{app_id}/"
        f"evaluationExpectations/{evaluation_expectation_id}"
    )
    evaluation_expectation = ces_v1beta.EvaluationExpectation(
        name=evaluation_expectation_name,
        display_name="Updated Evaluation Expectation",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_evaluation_expectation(
            evaluation_expectation=evaluation_expectation,
            update_mask=update_mask,
        )
        print(f"Created time: {response.create_time}")
        print(f"Display name: {response.display_name}")
        print(f"Updated evaluation expectation: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update evaluation expectation "
            f"(project_id={project_id}, location_id={location_id}, "
            f"app_id={app_id}, evaluation_expectation_id={evaluation_expectation_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_evaluationservice_evaluationexpectation_update]