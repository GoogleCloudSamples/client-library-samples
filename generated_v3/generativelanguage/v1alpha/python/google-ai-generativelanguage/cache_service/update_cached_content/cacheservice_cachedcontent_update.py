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

# [START generativelanguage_v1alpha_cacheservice_cachedcontent_update]
import sys

import google.api_core.exceptions
from google.ai import generativelanguage_v1alpha
from google.protobuf import duration_pb2, field_mask_pb2

client = generativelanguage_v1alpha.CacheServiceClient()


def update_cached_content(cached_content_id: str) -> None:
    """Use the update_cached_content method

    Args:
        cached_content_id: The server-generated ID of the cached content to update.
    """
    cached_content = generativelanguage_v1alpha.CachedContent(
        name=f"cachedContents/{cached_content_id}",
        ttl=duration_pb2.Duration(seconds=300),
    )
    update_mask = field_mask_pb2.FieldMask(paths=["ttl"])

    try:
        response = client.update_cached_content(
            cached_content=cached_content,
            update_mask=update_mask,
        )
        print(f"Updated cached content: {response.name}")
        print(f"Expiration time: {response.expire_time}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPIError as e:
        print(
            f"Error: UpdateCachedContent request failed for cached content {cached_content_id}: {e}",
            file=sys.stderr,
        )
# [END generativelanguage_v1alpha_cacheservice_cachedcontent_update]