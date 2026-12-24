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

# [START retail_v2beta_generativequestionservice_generativequestionconfigs_list]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta


def list_generative_question_configs(project_id: str, location_id: str, catalog_id: str) -> None:
    """Lists generative question configurations for a Retail catalog.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location of the catalog (usually 'global').
        catalog_id: The ID of the catalog, typically 'default_catalog'.
    """
    client = retail_v2beta.GenerativeQuestionServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"
    request = retail_v2beta.ListGenerativeQuestionConfigsRequest(parent=parent)

    try:
        response = client.list_generative_question_configs(request=request)
        print(f"Retrieved generative question configurations for catalog: {catalog_id}")
        if not response.generative_question_configs:
            print("No generative question configurations found.")
        for config in response.generative_question_configs:
            print(f"Catalog: {config.catalog}, Facet: {config.facet}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the catalog exists and the resource identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListGenerativeQuestionConfigs request failed for catalog {catalog_id} at location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2beta_generativequestionservice_generativequestionconfigs_list]