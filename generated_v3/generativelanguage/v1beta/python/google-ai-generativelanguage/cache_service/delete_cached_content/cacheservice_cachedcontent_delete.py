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

# [START generativelanguage_v1beta_cacheservice_cachedcontent_delete]
import sys

import google.api_core.exceptions
from google.ai import generativelanguage_v1beta

client = generativelanguage_v1beta.CacheServiceClient()


def delete_cached_content(cached_content_id: str) -> None:
    """Use the delete_cached_content method

    Args:
        cached_content_id: The server-generated ID of the cached content to delete (for example, 'c1234567890'). Read this value from a cached content creation or list response.
    """
    name = f"cachedContents/{cached_content_id}"

    try:
        client.delete_cached_content(name=name)
        print(f"Deleted cached content: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPIError as e:
        print(
            f"Error: DeleteCachedContent request failed for cached content {cached_content_id}: {e}",
            file=sys.stderr,
        )
# [END generativelanguage_v1beta_cacheservice_cachedcontent_delete]