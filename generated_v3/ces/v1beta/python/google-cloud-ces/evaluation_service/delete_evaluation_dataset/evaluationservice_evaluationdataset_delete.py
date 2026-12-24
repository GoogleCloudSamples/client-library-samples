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

# [START ces_v1beta_evaluationservice_evaluationdataset_delete]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.EvaluationServiceClient()


def delete_evaluation_dataset(
    project_id: str, location_id: str, app_id: str, evaluation_dataset_id: str
) -> None:
    """Deletes an evaluation dataset.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
        app_id: The ID of the CES App containing the evaluation dataset.
        evaluation_dataset_id: The ID of the evaluation dataset to delete.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/apps/{app_id}/"
        f"evaluationDatasets/{evaluation_dataset_id}"
    )

    request = ces_v1beta.DeleteEvaluationDatasetRequest(name=name)

    try:
        client.delete_evaluation_dataset(request=request)
        print(f"Deleted evaluation dataset: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete evaluation dataset {evaluation_dataset_id} "
            f"in app {app_id} (project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_evaluationservice_evaluationdataset_delete]