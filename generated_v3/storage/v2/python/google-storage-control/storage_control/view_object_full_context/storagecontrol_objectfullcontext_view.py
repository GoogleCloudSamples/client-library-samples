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

# [START storage_v2_storagecontrol_view_object_full_context]
import sys

import google.api_core.exceptions
from google.cloud import storage_control_v2


def view_object_full_context(
    project_id: str, bucket_id: str, object_id: str, context_key: str
) -> None:
    """Retrieves full context for a Cloud Storage object.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        bucket_id: ID of the bucket (for example, 'example-bucket-id').
        object_id: ID of the object (for example, 'example-object-id').
        context_key: The key of the object context to retrieve (for example, 'example-context-key').
    """
    client = storage_control_v2.StorageControlClient()

    name = f"projects/_/buckets/{bucket_id}/objects/{object_id}"

    request = storage_control_v2.ViewObjectFullContextRequest(
        name=name,
        context_key=context_key,
    )

    try:
        response = client.view_object_full_context(request=request)
        print(f"Create Time: {response.create_time}")
        print(f"Key: {response.key}")
        print(f"Value: {response.value}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"error: object or context not found for project_id={project_id}, "
            f"bucket_id={bucket_id}, object_id={object_id}, context_key={context_key}: {e}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to view object full context for project_id={project_id}, "
            f"bucket_id={bucket_id}, object_id={object_id}, context_key={context_key}: {e}",
            file=sys.stderr,
        )
        raise
# [END storage_v2_storagecontrol_view_object_full_context]