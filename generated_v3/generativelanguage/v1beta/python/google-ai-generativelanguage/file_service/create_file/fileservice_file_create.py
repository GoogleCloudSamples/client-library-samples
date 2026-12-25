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

# [START generativelanguage_v1beta_fileservice_file_create]
import sys

from google.ai import generativelanguage_v1beta
from google.api_core import exceptions


def create_file(file_id: str) -> None:
    """Creates a file in FileService.

    Args:
        file_id: Identifier for the file, containing up to 40 lowercase
            alphanumeric characters or dashes.
    """
    client = generativelanguage_v1beta.FileServiceClient()

    file = generativelanguage_v1beta.File(
        name=f"files/{file_id}",
        display_name="example-file",
    )
    request = generativelanguage_v1beta.CreateFileRequest(file=file)

    try:
        response = client.create_file(request=request)
        print(f"Created file: {response.file.name}")
    except exceptions.AlreadyExists as e:
        print(
            f"Error: Choose a unique file identifier or verify existing resources: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateFile request failed for file {file_id}: {e}",
            file=sys.stderr,
        )
# [END generativelanguage_v1beta_fileservice_file_create]