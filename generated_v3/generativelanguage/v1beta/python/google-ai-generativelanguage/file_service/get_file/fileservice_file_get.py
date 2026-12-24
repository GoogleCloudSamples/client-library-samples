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

# [START generativelanguage_v1beta_fileservice_file_get]
import sys

import google.api_core.exceptions
from google.ai import generativelanguage_v1beta

client = generativelanguage_v1beta.FileServiceClient()


def get_file(file_id: str) -> None:
    """Retrieve metadata for an existing File resource.

    Args:
        file_id: The identifier of the file to retrieve, containing up to 40 lowercase alphanumeric characters or hyphens, read from an existing File resource.
    """
    name = f"files/{file_id}"

    try:
        response = client.get_file(name=name)
        print(f"File Name: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"MIME Type: {response.mime_type}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPIError as e:
        print(
            f"Error: GetFile request failed for file {file_id}: {e}",
            file=sys.stderr,
        )
# [END generativelanguage_v1beta_fileservice_file_get]