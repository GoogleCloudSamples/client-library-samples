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

# [START translate_v3_translationservice_examples_list]
import sys

import google.api_core.exceptions
from google.cloud import translate_v3


def list_examples(project_id: str, location_id: str, dataset_id: str) -> None:
    """Lists examples in an AutoML Translation dataset.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the dataset is located (for
          example, 'us-central1').
        dataset_id: The ID of the dataset to list examples from.
    """
    client = translate_v3.TranslationServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}/datasets/{dataset_id}"

    request = translate_v3.ListExamplesRequest(parent=parent)

    try:
        response = client.list_examples(request=request)
        count = 0
        for example in response:
            count += 1
            print(f"Example name: {example.name}")
            print(f"Source text: {example.source_text}")
            print(f"Target text: {example.target_text}")

        if count == 0:
            print(f"No examples found in dataset {dataset_id}.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the dataset exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListExamples request failed for dataset {dataset_id} in "
            f"location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END translate_v3_translationservice_examples_list]