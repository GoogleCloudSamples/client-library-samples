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

# [START generativelanguage_v1beta_cacheservice_cachedcontents_list]
import sys

import google.api_core.exceptions
from google.ai import generativelanguage_v1beta

client = generativelanguage_v1beta.CacheServiceClient()


def list_cached_contents() -> None:
    """Lists cached contents using CacheServiceClient."""
    try:
        request = generativelanguage_v1beta.ListCachedContentsRequest(
            page_size=10,
        )
        page_result = client.list_cached_contents(request=request)
        for cached_content in page_result:
            print(f"Cached content name: {cached_content.name}")
            print(f"Model: {cached_content.model}")
            print(f"Expire time: {cached_content.expire_time}")
    except google.api_core.exceptions.PermissionDenied as e:
        print(
            f"Error: Check that the configured credentials have permission to list cached contents: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(f"Error: ListCachedContents request failed: {e}", file=sys.stderr)
# [END generativelanguage_v1beta_cacheservice_cachedcontents_list]