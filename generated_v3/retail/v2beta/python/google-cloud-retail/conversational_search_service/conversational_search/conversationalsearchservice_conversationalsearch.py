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

# [START retail_v2beta_conversationalsearchservice_conversational_search]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta


def conversational_search(project_id: str, visitor_id: str) -> None:
    """Performs conversational search on a retail catalog.

    Args:
        project_id: The Google Cloud project ID.
        visitor_id: A unique identifier for tracking visitors, such as a device
          HTTP cookie or session string.
    """
    client = retail_v2beta.ConversationalSearchServiceClient()

    placement = (
        f"projects/{project_id}/locations/global/catalogs/default_catalog/placements/default_search"
    )
    branch = (
        f"projects/{project_id}/locations/global/catalogs/default_catalog/branches/0"
    )

    request = retail_v2beta.ConversationalSearchRequest(
        placement=placement,
        branch=branch,
        visitor_id=visitor_id,
        query="running shoes",
    )

    try:
        response_stream = client.conversational_search(request=request)
        for response in response_stream:
            print(f"Conversation ID: {response.conversation_id}")
    except google.api_core.exceptions.InvalidArgument as e:
        print(
            f"Error: Verify the placement, branch, and visitor ID formats: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the catalog and placement exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ConversationalSearch request failed for placement {placement} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2beta_conversationalsearchservice_conversational_search]