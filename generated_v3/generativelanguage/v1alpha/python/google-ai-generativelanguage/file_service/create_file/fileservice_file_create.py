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

# [START generativelanguage_v1alpha_fileservice_file_create]
import sys

import google.api_core.exceptions
from google.ai import generativelanguage_v1alpha

client = generativelanguage_v1alpha.FileServiceClient()


def create_file(file_id: str) -> None:
    """Creates a file resource.

    Args:
        file_id: The client-specified identifier of the file to create. Can contain up to 40 lowercase alphanumeric characters or dashes, and cannot start or end with a dash. If omitted, the service generates a unique identifier.
    """
    file = generativelanguage_v1alpha.File(
        display_name="Sample File",
    )
    if file_id:
        file.name = f"files/{file_id}"

    request = generativelanguage_v1alpha.CreateFileRequest(file=file)

    try:
        response = client.create_file(request=request)
        print(f"Created file: {response.file.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Choose a unique file ID or leave it unset: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateFile request failed for file '{file_id}': {e}",
            file=sys.stderr,
        )
# [END generativelanguage_v1alpha_fileservice_file_create]