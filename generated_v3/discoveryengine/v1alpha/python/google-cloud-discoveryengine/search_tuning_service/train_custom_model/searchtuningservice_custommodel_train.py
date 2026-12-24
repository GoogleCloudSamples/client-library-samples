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

# [START discoveryengine_v1alpha_searchtuningservice_train_custom_model]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.SearchTuningServiceClient()


def train_custom_model(
    project_id: str,
    location_id: str,
    collection_id: str,
    data_store_id: str,
    bucket_name: str,
) -> None:
    """Trains a custom search model for a data store.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region or location (for example, 'global').
        collection_id: The collection ID (for example, 'default_collection').
        data_store_id: The ID of the target DataStore (for example, 'default_data_store').
        bucket_name: The Cloud Storage bucket containing training data files.
    """
    data_store = (
        f"projects/{project_id}/locations/{location_id}/"
        f"collections/{collection_id}/dataStores/{data_store_id}"
    )

    request = discoveryengine_v1alpha.TrainCustomModelRequest(
        data_store=data_store,
        model_type="search-tuning",
        gcs_training_input=discoveryengine_v1alpha.TrainCustomModelRequest.GcsTrainingInput(
            corpus_data_path=f"gs://{bucket_name}/corpus.jsonl",
            query_data_path=f"gs://{bucket_name}/queries.jsonl",
            train_data_path=f"gs://{bucket_name}/train.tsv",
        ),
    )

    try:
        operation = client.train_custom_model(request=request)
        print(f"Operation Name: {operation.operation.name}")
        print(f"Operation Done: {operation.done()}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to train custom model for data store {data_store} "
            f"(project_id={project_id}, location_id={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_searchtuningservice_train_custom_model]