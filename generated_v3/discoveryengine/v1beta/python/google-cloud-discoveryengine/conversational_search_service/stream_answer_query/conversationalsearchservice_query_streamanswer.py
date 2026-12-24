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

# [START discoveryengine_v1beta_conversationalsearchservice_stream_answer_query]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta


def stream_answer_query(project_id: str, engine_id: str, location_id: str) -> None:
    """Streams an answer to a query using the Conversational Search Service.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        engine_id: ID of the Data Store or Engine (for example, 'example-engine-id').
        location_id: The geographic location of the engine, such as 'global'.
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
        f"projects/{project_id}/locations/{location_id}/collections/default_collection"
        f"/engines/{engine_id}/servingConfigs/default_serving_config"
    )
    query = discoveryengine_v1beta.Query(text="What is Vertex AI Search?")

    request = discoveryengine_v1beta.AnswerQueryRequest(
        serving_config=serving_config,
        query=query,
    )

    try:
        response_stream = client.stream_answer_query(request=request)
        for response in response_stream:
            if response.answer.answer_text:
                print(f"Answer chunk: {response.answer.answer_text}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: stream_answer_query failed (project_id={project_id}, engine_id={engine_id}, location_id={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1beta_conversationalsearchservice_stream_answer_query]