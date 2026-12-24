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

# [START generativelanguage_v1alpha_cacheservice_cachedcontent_get]
import sys

import google.api_core.exceptions
from google.ai import generativelanguage_v1alpha

client = generativelanguage_v1alpha.CacheServiceClient()


def get_cached_content(cached_content_id: str) -> None:
    """Use the get_cached_content method to retrieve metadata for cached content.

    Args:
        cached_content_id: The server-generated ID of the cached content.
    """
    name = f"cachedContents/{cached_content_id}"

    request = generativelanguage_v1alpha.GetCachedContentRequest(name=name)

    try:
        response = client.get_cached_content(request=request)
        print(f"Retrieved cached content: {response.name}")
        print(f"Model: {response.model}")
        print(f"Display name: {response.display_name}")
        print(f"Expires at: {response.expire_time}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetCachedContent request failed for cached content {cached_content_id}: {e}",
            file=sys.stderr,
        )
# [END generativelanguage_v1alpha_cacheservice_cachedcontent_get]