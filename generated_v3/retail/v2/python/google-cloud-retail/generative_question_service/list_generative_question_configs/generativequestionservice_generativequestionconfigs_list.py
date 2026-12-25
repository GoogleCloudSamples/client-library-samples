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

# [START retail_v2_generativequestionservice_generativequestionconfigs_list]
import sys

from google.api_core import exceptions
from google.cloud import retail_v2


def list_generative_question_configs(
    project_id: str, location_id: str, catalog_id: str
) -> None:
    """List generative question configurations for a Retail catalog.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the catalog is provisioned (typically 'global').
        catalog_id: The ID of the Retail catalog, typically 'default_catalog'.
    """
    client = retail_v2.GenerativeQuestionServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"

    request = retail_v2.ListGenerativeQuestionConfigsRequest(parent=parent)

    try:
        response = client.list_generative_question_configs(request=request)
        print(
            f"Retrieved {len(response.generative_question_configs)} generative question configuration(s)."
        )
        for config in response.generative_question_configs:
            print(f"Catalog: {config.catalog}")
            print(f"Facet: {config.facet}")
            print(f"Final question: {config.final_question}")
            print(f"Allowed in conversation: {config.allowed_in_conversation}")
    except exceptions.NotFound as exc:
        print(
            f"Error: Check that the catalog exists and the identifiers are correct: {exc}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPIError as exc:
        print(
            f"Error: ListGenerativeQuestionConfigs request failed for catalog {catalog_id} in location {location_id} and project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2_generativequestionservice_generativequestionconfigs_list]