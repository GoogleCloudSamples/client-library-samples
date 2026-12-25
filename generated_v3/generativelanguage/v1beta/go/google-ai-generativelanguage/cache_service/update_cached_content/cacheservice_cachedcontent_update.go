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

// [START generativelanguage_v1beta_cacheservice_cachedcontent_update]

import (
	"context"
	"fmt"
	"io"
	"time"

	generativelanguage "cloud.google.com/go/ai/generativelanguage/apiv1beta"
	"cloud.google.com/go/ai/generativelanguage/apiv1beta/generativelanguagepb"
	"google.golang.org/protobuf/proto"
	"google.golang.org/protobuf/types/known/durationpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateCachedContent updates the expiration duration of an existing cached content resource.
func updateCachedContent(ctx context.Context, w io.Writer, cachedContentID string) error {
	cachedContent := &generativelanguagepb.CachedContent{
		Name: proto.String(fmt.Sprintf("cachedContents/%s", cachedContentID)),
		Expiration: &generativelanguagepb.CachedContent_Ttl{
			Ttl: durationpb.New(300 * time.Second),
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"ttl"},
	}

	client, err := generativelanguage.NewCacheClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CacheClient: %w", err)
	}
	defer client.Close()

	req := &generativelanguagepb.UpdateCachedContentRequest{
		CachedContent: cachedContent,
		UpdateMask:    updateMask,
	}

	resp, err := client.UpdateCachedContent(ctx, req)
	if err != nil {
		return fmt.Errorf("updating cached content %q: %w", cachedContentID, err)
	}

	fmt.Fprintf(w, "Updated cached content: %s\n", resp.GetName())
	return nil
}

// [END generativelanguage_v1beta_cacheservice_cachedcontent_update]