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

# [START discoveryengine_v1alpha_searchtuningservice_custommodels_list]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.SearchTuningServiceClient()


def list_custom_models(
    project_id: str,
    location_id: str,
    collection_id: str,
    data_store_id: str,
) -> None:
    """Lists custom models associated with a Data Store.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (for example, 'global').
        collection_id: The collection ID (typically 'default_collection').
        data_store_id: The caller-chosen ID of an existing Data Store to list custom models from.
    """
    data_store = (
        f"projects/{project_id}/locations/{location_id}"
        f"/collections/{collection_id}/dataStores/{data_store_id}"
    )

    request = discoveryengine_v1alpha.ListCustomModelsRequest(
        data_store=data_store,
    )

    try:
        response = client.list_custom_models(request=request)
        for custom_model in response.models:
            print(f"Model ID: {custom_model.model_id}")
            print(f"Model version: {custom_model.model_version}")
        print(f"Listed custom models for data store: {data_store_id}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListCustomModels request failed for data store {data_store_id} "
            f"in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END discoveryengine_v1alpha_searchtuningservice_custommodels_list]