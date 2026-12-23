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

# [START retail_v2alpha_generativequestionservice_generativequestionconfigs_list]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha


def list_generative_question_configs(
    project_id: str, location_id: str, catalog_id: str
) -> None:
    """Lists generative question configurations for a Retail catalog.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the catalog resides.
        catalog_id: The ID of the Retail catalog.
    """
    client = retail_v2alpha.GenerativeQuestionServiceClient()

    parent = (
        f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"
    )

    request = retail_v2alpha.ListGenerativeQuestionConfigsRequest(parent=parent)

    try:
        response = client.list_generative_question_configs(request=request)
        print(
            f"Retrieved {len(response.generative_question_configs)} generative"
            f" question configuration(s) for catalog '{catalog_id}'."
        )
        for config in response.generative_question_configs:
            print(f"Config facet: {config.facet}")
            print(f"Final question: {config.final_question}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            "Error: ListGenerativeQuestionConfigs request failed for catalog"
            f" {catalog_id} in project {project_id} and location"
            f" {location_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_generativequestionservice_generativequestionconfigs_list]