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

# [START cloudresourcemanager_v3_tagbindings_tagbindings_list]
import sys

import google.api_core.exceptions
from google.cloud import resourcemanager_v3

client = resourcemanager_v3.TagBindingsClient()


def list_tag_bindings(project_id: str) -> None:
    """Lists tag bindings for a Google Cloud project.

    Args:
        project_id: The Google Cloud project ID whose tag bindings will be listed.
    """
    parent = f"//cloudresourcemanager.googleapis.com/projects/{project_id}"

    try:
        request = resourcemanager_v3.ListTagBindingsRequest(parent=parent)
        response = client.list_tag_bindings(request=request)

        for tag_binding in response:
            print(f"Tag binding: {tag_binding.name}")
            print(f"Tag value: {tag_binding.tag_value}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListTagBindings request failed for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END cloudresourcemanager_v3_tagbindings_tagbindings_list]