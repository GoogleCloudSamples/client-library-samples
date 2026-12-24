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

# [START storage_v2_storagecontrol_anywherecaches_list]
import sys

import google.api_core.exceptions
from google.cloud import storage_control_v2


def list_anywhere_caches(project_id: str, bucket_id: str) -> None:
    """Lists Anywhere Cache instances for a Cloud Storage bucket.

    Args:
        project_id: The Google Cloud project ID hosting the Cloud Storage bucket.
        bucket_id: The name of an existing Cloud Storage bucket.
    """
    client = storage_control_v2.StorageControlClient()

    # Cloud Storage bucket resource names require '_' as the project segment in Storage Control API.
    parent = f"projects/_/buckets/{bucket_id}"

    request = storage_control_v2.ListAnywhereCachesRequest(
        parent=parent,
    )

    try:
        response = client.list_anywhere_caches(request=request)
        found = False
        for cache in response:
            found = True
            print(f"Anywhere Cache name: {cache.name}")
            print(f"Zone: {cache.zone}")
            print(f"State: {cache.state}")
        if not found:
            print(f"No Anywhere Cache instances found for bucket {bucket_id}.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListAnywhereCaches request failed for bucket {bucket_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END storage_v2_storagecontrol_anywherecaches_list]