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

# [START discoveryengine_v1_searchtuningservice_train_custom_model]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1

client = discoveryengine_v1.SearchTuningServiceClient()


def train_custom_model(
    project_id: str,
    location_id: str,
    collection_id: str,
    data_store_id: str,
    bucket_name: str,
) -> None:
    """Trains a custom search model for a data store.

    Args:
        project_id: The Google Cloud project ID (for example,
            'example-project-id').
        location_id: The Google Cloud location ID (for example, 'global' or
            'us').
        collection_id: The ID of the collection (for example,
            'default_collection').
        data_store_id: The ID of the data store to train the custom model on
            (for example, 'default_data_store').
        bucket_name: The Cloud Storage bucket name containing the training
            files (`corpus.jsonl`, `query.jsonl`, and `train.tsv`).
    """
    data_store = (
        f"projects/{project_id}/locations/{location_id}/collections/"
        f"{collection_id}/dataStores/{data_store_id}"
    )

    gcs_training_input = discoveryengine_v1.TrainCustomModelRequest.GcsTrainingInput(
        corpus_data_path=f"gs://{bucket_name}/corpus.jsonl",
        query_data_path=f"gs://{bucket_name}/query.jsonl",
        train_data_path=f"gs://{bucket_name}/train.tsv",
    )

    request = discoveryengine_v1.TrainCustomModelRequest(
        data_store=data_store,
        model_type="search-tuning",
        gcs_training_input=gcs_training_input,
    )

    try:
        operation = client.train_custom_model(request=request)
        print(f"Operation Name: {operation.operation.name}")
        print(f"Operation Done: {operation.done()}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to train custom model for project_id={project_id}, "
            f"location_id={location_id}, collection_id={collection_id}, "
            f"data_store_id={data_store_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1_searchtuningservice_train_custom_model]