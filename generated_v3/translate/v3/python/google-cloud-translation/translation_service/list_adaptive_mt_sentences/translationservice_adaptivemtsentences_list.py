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

# [START translate_v3_translationservice_adaptivemtsentences_list]
import sys

import google.api_core.exceptions
from google.cloud import translate_v3

client = translate_v3.TranslationServiceClient()


def list_adaptive_mt_sentences(
    project_id: str,
    location_id: str,
    adaptive_mt_dataset_id: str,
    adaptive_mt_file_id: str,
) -> None:
    """Lists Adaptive MT sentences for an imported file.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the service is located, such
          as 'us-central1'.
        adaptive_mt_dataset_id: The ID of the Adaptive MT dataset.
        adaptive_mt_file_id: The ID of the Adaptive MT file.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"adaptiveMtDatasets/{adaptive_mt_dataset_id}/"
        f"adaptiveMtFiles/{adaptive_mt_file_id}"
    )

    try:
        response = client.list_adaptive_mt_sentences(parent=parent)
        for sentence in response:
            print(f"Sentence: {sentence.name}")
            print(f"  Source sentence: {sentence.source_sentence}")
            print(f"  Target sentence: {sentence.target_sentence}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: ListAdaptiveMtSentences request failed for file {adaptive_mt_file_id} "
            f"in dataset {adaptive_mt_dataset_id}, project {project_id}, location {location_id}: {exc}",
            file=sys.stderr,
        )


# [END translate_v3_translationservice_adaptivemtsentences_list]