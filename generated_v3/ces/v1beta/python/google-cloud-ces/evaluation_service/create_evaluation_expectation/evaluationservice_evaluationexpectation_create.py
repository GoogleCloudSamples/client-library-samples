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

# [START ces_v1beta_evaluationservice_evaluationexpectation_create]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.EvaluationServiceClient()


def create_evaluation_expectation(
    project_id: str,
    location_id: str,
    app_id: str,
    evaluation_expectation_id: str,
) -> None:
    """Create an evaluation expectation for a CES app.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the app is located (for example, 'us').
        app_id: The ID of the parent App (for example, 'example-app-id').
        evaluation_expectation_id: The caller-chosen ID to use for the evaluation expectation (for example, 'example-expectation-id'). If omitted or empty, the server automatically assigns a unique ID.
    """
    evaluation_expectation = ces_v1beta.EvaluationExpectation(
        display_name="Politeness and Accuracy Expectation",
        llm_criteria=ces_v1beta.EvaluationExpectation.LlmCriteria(
            prompt="Evaluate whether the agent responded politely and answered all customer queries accurately."
        ),
    )
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"

    try:
        response = client.create_evaluation_expectation(
            parent=parent,
            evaluation_expectation=evaluation_expectation,
            evaluation_expectation_id=evaluation_expectation_id,
        )
        print(f"Created evaluation expectation: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create evaluation expectation "
            f"(project_id={project_id}, location_id={location_id}, "
            f"app_id={app_id}, evaluation_expectation_id={evaluation_expectation_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_evaluationservice_evaluationexpectation_create]