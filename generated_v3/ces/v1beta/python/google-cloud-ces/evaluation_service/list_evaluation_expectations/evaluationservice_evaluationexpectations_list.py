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

# [START ces_v1beta_evaluationservice_evaluationexpectations_list]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta


def list_evaluation_expectations(
    project_id: str, location_id: str, app_id: str
) -> None:
    """Lists evaluation expectations in a Customer Engagement Suite app.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location hosting the CES app.
        app_id: The ID of the CES app containing the evaluation expectations.
    """
    client = ces_v1beta.EvaluationServiceClient(transport="rest")

    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"

    request = ces_v1beta.ListEvaluationExpectationsRequest(
        parent=parent,
    )

    try:
        response = client.list_evaluation_expectations(request=request)
        for expectation in response:
            print(f"Expectation name: {expectation.name}")
            if expectation.display_name:
                print(f"Display name: {expectation.display_name}")
            if expectation.create_time:
                print(f"Creation date: {expectation.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list evaluation expectations for project={project_id}, "
            f"location={location_id}, app={app_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_evaluationservice_evaluationexpectations_list]