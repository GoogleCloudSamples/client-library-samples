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

# [START discoveryengine_v1beta_searchtuningservice_custommodels_list]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta

client = discoveryengine_v1beta.SearchTuningServiceClient()


def list_custom_models(
    project_id: str, location_id: str, collection_id: str, data_store_id: str
) -> None:
    """Lists custom models associated with a data store.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location ID (for example, 'global' or 'us').
        collection_id: The collection ID (for example, 'default_collection').
        data_store_id: The target data store ID (for example, 'example-data-store-id').
    """
    data_store = (
        f"projects/{project_id}/locations/{location_id}/"
        f"collections/{collection_id}/dataStores/{data_store_id}"
    )

    request = discoveryengine_v1beta.ListCustomModelsRequest(
        data_store=data_store,
    )

    try:
        response = client.list_custom_models(request=request)
        print(f"Custom Models Count: {len(response.models)}")
        for model in response.models:
            print(f"Model ID: {model.model_id}")
            print(f"Model Version: {model.model_version}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        detail = str(e).replace("\n", " ")
        print(
            f"error: failed to list custom models for project_id={project_id!r}, "
            f"location_id={location_id!r}, collection_id={collection_id!r}, "
            f"data_store_id={data_store_id!r}: {detail}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1beta_searchtuningservice_custommodels_list]