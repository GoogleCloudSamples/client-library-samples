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

# [START discoveryengine_v1beta_conversationalsearchservice_answer_query]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta


def answer_query(project_id: str, location_id: str, data_store_id: str) -> None:
    """Generates an answer to a query using a data store serving configuration.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location ID (for example, 'global').
        data_store_id: The ID of the data store (for example,
          'example-data-store-id').
    """
    client_options = (
        ClientOptions(api_endpoint=f"{location_id}-discoveryengine.googleapis.com")
        if location_id != "global"
        else None
    )
    client = discoveryengine_v1beta.ConversationalSearchServiceClient(
        client_options=client_options
    )

    serving_config = (
        f"projects/{project_id}/locations/{location_id}/collections/default_collection/"
        f"engines/{data_store_id}/servingConfigs/default_serving_config"
    )
    query = discoveryengine_v1beta.Query(text="What is Vertex AI Search?")

    request = discoveryengine_v1beta.AnswerQueryRequest(
        serving_config=serving_config,
        query=query,
    )

    try:
        response = client.answer_query(request=request)
        print(f"Answer: {response.answer.answer_text}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: answer_query failed for project={project_id}, "
            f"location={location_id}, data_store={data_store_id}: {e.message}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1beta_conversationalsearchservice_answer_query]