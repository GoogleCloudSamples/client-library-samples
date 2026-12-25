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

# [START cloudresourcemanager_v3_tagkeys_tagkey_create]
import sys
import uuid

import google.api_core.exceptions
from google.cloud import resourcemanager_v3


def create_tag_key(project_id: str) -> None:
    """Creates a TagKey resource.

    Args:
        project_id: The Google Cloud project ID that parents the new TagKey.
    """
    client = resourcemanager_v3.TagKeysClient()

    tag_key = resourcemanager_v3.TagKey(
        parent=f"projects/{project_id}",
        short_name=f"env_{uuid.uuid4().hex[:8]}",
        description="Environment classification tag key",
    )

    try:
        # CreateTagKey is a long-running operation.
        operation = client.create_tag_key(tag_key=tag_key)
        response = operation.result()
        print(f"Created TagKey: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Check that the tag key short name is unique within the parent: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateTagKey request failed for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END cloudresourcemanager_v3_tagkeys_tagkey_create]