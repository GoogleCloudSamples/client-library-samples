// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START speech_v1p1beta1_adaptation_customclasses_list]

import (
	"context"
	"fmt"
	"io"

	speech "cloud.google.com/go/speech/apiv1p1beta1"
	speechpb "cloud.google.com/go/speech/apiv1p1beta1/speechpb"
	"google.golang.org/api/iterator"
)

// listCustomClasses lists speech adaptation custom classes for a project and location.
func listCustomClasses(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := speech.NewAdaptationClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAdaptationClient failed: %w", err)
	}
	defer client.Close()

	req := &speechpb.ListCustomClassesRequest{
		Parent: parent,
	}

	it := client.ListCustomClasses(ctx, req)
	for {
		customClass, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("ListCustomClasses failed: %w", err)
		}
		fmt.Fprintf(w, "Custom class: %s\n", customClass.GetName())
	}

	return nil
}

// [END speech_v1p1beta1_adaptation_customclasses_list]