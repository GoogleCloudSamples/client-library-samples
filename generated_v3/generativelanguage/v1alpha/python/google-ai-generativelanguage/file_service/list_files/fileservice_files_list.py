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

# [START generativelanguage_v1alpha_fileservice_files_list]
import sys

import google.api_core.exceptions
from google.ai import generativelanguage_v1alpha

client = generativelanguage_v1alpha.FileServiceClient()


def list_files() -> None:
    """Lists files uploaded to the File API.

    Args:

    """
    try:
        request = generativelanguage_v1alpha.ListFilesRequest(page_size=10)
        page_result = client.list_files(request=request)

        for file_resource in page_result:
            print(f"File: {file_resource.name}")
            print(f"Display Name: {file_resource.display_name}")
            print(f"MIME Type: {file_resource.mime_type}")
            print(f"URI: {file_resource.uri}")
    except google.api_core.exceptions.PermissionDenied as e:
        print(
            f"Error: Verify that the credentials have access to the File API: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(f"Error: ListFiles operation failed: {e}", file=sys.stderr)
# [END generativelanguage_v1alpha_fileservice_files_list]