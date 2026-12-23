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

# [START generativelanguage_v1beta_fileservice_files_list]
import sys

import google.api_core.exceptions
from google.ai import generativelanguage_v1beta

client = generativelanguage_v1beta.FileServiceClient()


def list_files() -> None:
    """List metadata for files uploaded to the Generative Language API."""
    try:
        request = generativelanguage_v1beta.ListFilesRequest(page_size=10)
        page_result = client.list_files(request=request)

        for file in page_result:
            print(f"File Name: {file.name}")
            print(f"Display Name: {file.display_name}")
            print(f"MIME Type: {file.mime_type}")
            print(f"State: {file.state.name}")
    except google.api_core.exceptions.PermissionDenied as e:
        print(
            f"Error: Verify authentication credentials and API access: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(f"Error: ListFiles request failed: {e}", file=sys.stderr)
# [END generativelanguage_v1beta_fileservice_files_list]