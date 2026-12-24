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

# [START retail_v2beta_modelservice_models_list]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta

client = retail_v2beta.ModelServiceClient()


def list_models(location_id: str, catalog_id: str, project_id: str) -> None:
    """List recommendation models in a catalog.

    Args:
        location_id: The Google Cloud location for the Retail service, typically 'global'.
        catalog_id: The catalog identifier, typically 'default_catalog'.
        project_id: The Google Cloud project ID.
    """
    parent = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"

    try:
        request = retail_v2beta.ListModelsRequest(parent=parent)
        page_result = client.list_models(request=request)

        for model in page_result:
            print(f"Model: {model.name}")
            print(f"Display name: {model.display_name}")
            print(f"Type: {model.type_}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Verify that the parent catalog exists and the identifiers are correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: ListModels request failed for catalog {catalog_id} in project {project_id} and location {location_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2beta_modelservice_models_list]