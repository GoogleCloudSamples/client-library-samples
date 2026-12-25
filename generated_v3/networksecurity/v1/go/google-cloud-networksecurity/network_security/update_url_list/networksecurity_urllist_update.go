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

// [START networksecurity_v1_networksecurity_urllist_update]

import (
	"context"
	"fmt"
	"io"

	networksecurity "cloud.google.com/go/networksecurity/apiv1"
	"cloud.google.com/go/networksecurity/apiv1/networksecuritypb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateUrlList updates the description of an existing URL list.
func updateUrlList(ctx context.Context, w io.Writer, projectID string, locationID string, urlListID string) error {
	client, err := networksecurity.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating Network Security client: %w", err)
	}
	defer client.Close()

	name := fmt.Sprintf("projects/%s/locations/%s/urlLists/%s", projectID, locationID, urlListID)
	urlList := &networksecuritypb.UrlList{
		Name:        name,
		Description: "Updated description for the URL list",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	req := &networksecuritypb.UpdateUrlListRequest{
		UpdateMask: updateMask,
		UrlList:    urlList,
	}

	op, err := client.UpdateUrlList(ctx, req)
	if err != nil {
		return fmt.Errorf("updating URL list %q in project %q, location %q: %w", urlListID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for URL list update %q in project %q, location %q: %w", urlListID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Updated URL list: %s\n", resp.GetName())
	return nil
}

// [END networksecurity_v1_networksecurity_urllist_update]